package com.example.ev_am_m5

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.ev_am_m5.databinding.ShoesDesingRvBinding

class ShoesAdapter( private val lista :List<ShoesModel>,
                   private val onAgregarClick: (ShoesModel) ->Unit) :
    RecyclerView.Adapter<ShoesAdapter.ShoesViewHolder>(){





    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ShoesViewHolder {

        val binding = ShoesDesingRvBinding.inflate(
            LayoutInflater.from(parent.context),parent,
            false
        )

        return ShoesViewHolder(binding)

    }

    override fun onBindViewHolder(holder: ShoesViewHolder, position: Int
    ) {
         holder.bind(lista[position])
    }

    override fun getItemCount(): Int = lista.size


    inner class ShoesViewHolder(
        private val binding: ShoesDesingRvBinding
    ) : RecyclerView.ViewHolder(binding.root){

        fun bind(shoes : ShoesModel){

            binding.txtNombre.text = shoes.nombre
            binding.txtPrecio.text= "$${shoes.precio}"

            // Cargar imagen con Glide
            Glide.with(binding.root.context)
                .load(shoes.urlImagen)
                .centerCrop()
                .into(binding.imgShoes)


            binding.btnAgregar.setOnClickListener {
                onAgregarClick(shoes)
            }

        }



    }








}